package servicio.asyncService;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import comercial.sesion.upload.ArchivosAvanceLecturas;
import helper.Ses;
import helper.SubirFicheroAvanceLecturas;
import helper.Utiles_Convert_Entidad_TO;
import medicion.delegate.DelegateMedicion;
import net.sf.json.JSONObject;
import pojo.entity.SesScheduledTask;
import servicio.ServicioSubirFicheros;
import to.TO_LevantaLecturaRechazo;
import org.springframework.core.io.Resource;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import org.springframework.core.io.ResourceLoader;

@Service
public class AsyncServiceProcesarAvanceLecturas {

  private static Logger verlog = LoggerFactory.getLogger(AsyncServiceProcesarAvanceLecturas.class);

  private TaskExecutor executor;

  @Autowired
  private ResourceLoader resourceLoader;
  @Autowired
  private DelegateMedicion delegateMedicion;
  @Autowired
  ServicioSubirFicheros servicioSubirFicheros;
  @Autowired
  ArchivosAvanceLecturas archivosAvanceLecturas;

  public TaskExecutor getExecutor() {
    return executor;
  }

  @Autowired
  @Qualifier("mySesTaskExecutor")
  public void setExecutor(TaskExecutor executor) {
    this.executor = executor;
  }

  public void executeAsyncTaskExcelEnqueue() {
    executor.execute(new Runnable() {
      @Override
      public void run() {
        try {
          
          String folderPath = archivosAvanceLecturas.getFolderPath();
          
          if (StringUtils.isBlank(folderPath)) {
            return;
          }
          
          File file = new File(folderPath);
          
          if (!file.exists() || !file.canWrite()) {
            return;
          }
          
          String fullPath = String.format("file:%s", folderPath);
          
          List<String> fileNames = readContentFromFolder(fullPath);

          if (fileNames.isEmpty()) {
            return;
          }

          for (String fileName : fileNames) {

            String[] statuses = {SesScheduledTask.STATUS_ENQUEUED,
                SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS,
                SesScheduledTask.STATUS_COMPLETED_SUCCESSFULLY, SesScheduledTask.STATUS_PROCESSING
            };
            
            SesScheduledTask task = delegateMedicion.searchTaskByNameAndStatuses(fileName, statuses);

            if (task != null) {
              continue;
            }
            
            String msg = String.format("PROCESO STATUS: el excel ha sido agregado a la COLA [%s]", Ses.getCurrentDatetime());

            SesScheduledTask o = new SesScheduledTask();
            o.setName(fileName);
            o.setDescripcion(fileName);
            o.setProcessOutput(buildMsg(msg));
            o.setStatus(SesScheduledTask.STATUS_ENQUEUED);
            o.setCreatedAt(new Date());
            o.setUpdatedAt(new Date());

            delegateMedicion.persistScheduledTask(o);
          }
        } catch (Exception e) {
          verlog.warn(e.toString(), e);
        }
      }
    });
  }

  public void executeAsyncTaskExcelProcessing() {
    executor.execute(new Runnable() {
      @Override
      public void run() {
        
        String folderPath = archivosAvanceLecturas.getFolderPath();
        
        if (StringUtils.isBlank(folderPath)) {
          return;
        }

        SesScheduledTask task = delegateMedicion.getFirstEnqueueTask();

        if (task == null) {
          return;
        }
        
        boolean isEnqueued = StringUtils.equalsIgnoreCase(task.getStatus(), SesScheduledTask.STATUS_ENQUEUED);
        
        if (!isEnqueued) {
          return;
        }

        try {
          String fileName = task.getName();

          if (StringUtils.isBlank(fileName)) {
            task.setStatus(SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS);
            String msg = String.format("PROCESO STATUS: ocurrio un error al procesar el excel (A001). [%s]", Ses.getCurrentDatetime());
            task.setProcessOutput(buildMsg(msg));
            task.setUpdatedAt(new Date());
            delegateMedicion.mergeScheduledTask(task);
            return;
          }
          
          String msg = String.format("PROCESO STATUS: el excel esta siendo PROCESADO. [%s]", Ses.getCurrentDatetime());
          task.setStatus(SesScheduledTask.STATUS_PROCESSING);
          task.setProcessOutput(buildMsg(msg));
          task.setUpdatedAt(new Date());
          int result = delegateMedicion.mergeScheduledTask(task);

          if (result <= 0) {
            return;
          }
          
          String fullPath = String.format("file:%s/", folderPath);
          SubirFicheroAvanceLecturas rpta = servicioSubirFicheros.procesarArchivoAvanceLecturas(fullPath, fileName);

          if (rpta == null) {
            String msg01 = String.format("PROCESO STATUS: ocurrio un error al procesar el excel (A002). [%s]", Ses.getCurrentDatetime());
            task.setStatus(SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS);
            task.setProcessOutput(buildMsg(msg01));
            task.setUpdatedAt(new Date());
            delegateMedicion.mergeScheduledTask(task);
            return;
          }

          TO_LevantaLecturaRechazo lecturaRechazo = Utiles_Convert_Entidad_TO.convierteLevantaLecturaRechazoATO(rpta.getLevantaLecturaRechazo());

          JSONObject o = new JSONObject();
          o.put("subidaExitosa", true);
          o.put("archivoProcesado", rpta.isArchivoProcesado());
          o.put("mensaje", rpta.getMensaje());
          o.put("mensajeArchivoProcesado", rpta.getMensajeArchivoProcesado());
          o.put("lecturaRechazo", lecturaRechazo);

          task.setStatus(SesScheduledTask.STATUS_COMPLETED_SUCCESSFULLY);
          task.setProcessOutput(o.toString());
          delegateMedicion.mergeScheduledTask(task);

        } catch (Exception e) {
          String msg02 = String.format("PROCESO STATUS: ocurrio un error al procesar el excel (A003). [%s]", Ses.getCurrentDatetime());
          task.setStatus(SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS);
          task.setProcessOutput(buildMsg(msg02));
          task.setUpdatedAt(new Date());
          delegateMedicion.mergeScheduledTask(task);
          verlog.warn(e.toString(), e);
        }
      }
    });
  }

  private List<String> readContentFromFolder(String folderPath) throws IOException {
    List<String> fileNames = new ArrayList<String>();
    Resource folderResource = resourceLoader.getResource(folderPath);

    if (folderResource.exists() && folderResource.getFile().isDirectory()) {
      File[] files = folderResource.getFile().listFiles(File::isFile);

      for (File file : files) {
        if (!Ses.isXlsFile(file)) {
          continue;
        }

        String fileName = file.getName();

        if (StringUtils.isBlank(fileName)) {
          continue;
        }

        fileNames.add(fileName);
      }
    }

    return fileNames;
  }

  private String buildMsg(String msg) {
    JSONObject o = new JSONObject();
    o.put("subidaExitosa", true);
    o.put("archivoProcesado", false);
    o.put("mensaje", msg);
    o.put("mensajeArchivoProcesado", "");
    o.put("lecturaRechazo", "");
    return o.toString();
  }
}
