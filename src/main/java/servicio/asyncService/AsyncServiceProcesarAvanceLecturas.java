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
          String folderPath = "file:C:/UPLOAD_SISGECO_FOLDER_3/";
          List<String> fileNames = readContentFromFolder(folderPath);

          if (fileNames.isEmpty()) {
            return;
          }

          for (String fileName : fileNames) {

            String[] statuses = {
              SesScheduledTask.STATUS_ENQUEUED, 
              SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS,
              SesScheduledTask.STATUS_COMPLETED_SUCCESSFULLY,
              SesScheduledTask.STATUS_PROCESSING
            };
            SesScheduledTask task = delegateMedicion.searchTaskByNameAndStatuses(fileName, statuses);

            if (task != null) {
              continue;
            }

            SesScheduledTask o = new SesScheduledTask();
            o.setName(fileName);
            o.setDescripcion(fileName);
            o.setProcessOutput(buildMsg("PROCESO STATUS: el excel ha sido agregado a la COLA"));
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

        SesScheduledTask task = delegateMedicion.getFirstEnqueueTask();

        if (task == null) {
          return;
        }

        try {
          String fileName = task.getName();

          if (StringUtils.isBlank(fileName)) {
            task.setStatus(SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS);
            task.setProcessOutput(buildMsg("PROCESO STATUS: ocurrio un error al procesar el excel (A001)."));
            delegateMedicion.mergeScheduledTask(task);
            return;
          }

          task.setStatus(SesScheduledTask.STATUS_PROCESSING);
          task.setProcessOutput(buildMsg("PROCESO STATUS: el excel esta siendo PROCESADO."));
          int result = delegateMedicion.mergeScheduledTask(task);

          if (result <= 0) {
            return;
          }

          String rutaFisica = "C:\\UPLOAD_SISGECO_FOLDER_3\\" + fileName;

          SubirFicheroAvanceLecturas rpta = servicioSubirFicheros.procesarArchivoAvanceLecturas(rutaFisica);

          if (rpta == null) {
            task.setStatus(SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS);
            task.setProcessOutput(buildMsg("PROCESO STATUS: ocurrio un error al procesar el excel (A002)."));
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
          task.setStatus(SesScheduledTask.STATUS_COMPLETED_WITH_ERRORS);
          task.setProcessOutput(buildMsg("PROCESO STATUS: ocurrio un error al procesar el excel (A003)."));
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
