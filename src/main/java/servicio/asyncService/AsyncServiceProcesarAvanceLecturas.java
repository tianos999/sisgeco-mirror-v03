package servicio.asyncService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.springframework.core.io.ResourceLoader;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Service
public class AsyncServiceProcesarAvanceLecturas {

  private static Logger verlog = LoggerFactory.getLogger(AsyncServiceProcesarAvanceLecturas.class);

  private TaskExecutor executor;
  
  @Autowired
  private ResourceLoader resourceLoader;

  public TaskExecutor getExecutor() {
    return executor;
  }

  @Autowired
  @Qualifier("mySesTaskExecutor")
  public void setExecutor(TaskExecutor executor) {
    this.executor = executor;
  }

  public void executeAsyncTaskExcelEnqueueProcess() {
    executor.execute(new Runnable() {
      @Override
      public void run() {
        try {

          String a = "";
          String ad = "";
          // String a = delegateFacturacion.generarPreFacturacion(anio, mes, id_provincia,
          // id_distrito, id_ciclo, usuario_responsable);
          
          
          String folderPath = "classpath:C:\\UPLOAD_SISGECO_FOLDER_3\\";
          //String folderPath = System.getProperty("java.io.tmpdir") + "/UPLOAD_SISGECO_FOLDER_2";
          //readFolderContentsFromClasspath(folderPath);
          
          readContentFromFolder(folderPath);
          


        } catch (Exception e) {
          verlog.warn(e.toString(), e);
        }
      }
    });
  }
  
  public void readFolderContentsFromClasspath(String folderPath) throws IOException {
      // ClassPathResource for a folder within the classpath
      Resource folderResource = new ClassPathResource(folderPath);
  
      // Get the File object (might not work if inside a JAR)
      File folder = folderResource.getFile();
  
      if (folder.exists() && folder.isDirectory()) {
          try (Stream<Path> paths = Files.list(folder.toPath())) {
              paths.forEach(path -> System.out.println("File/Folder in classpath: " + path.getFileName()));
          }
      } else {
          System.out.println("Folder not found or not a directory: " + folderPath);
      }
  }

  public List<String> readContentFromFolder(String folderPath) throws IOException {
    List<String> fileContents = new ArrayList<String>();
    // Assuming folderPath is relative to the classpath, e.g., "classpath:mydata/"
    // For a file system path: "file:C:/path/to/folder/"
    Resource folderResource = resourceLoader.getResource(folderPath);

    if (folderResource.exists() && folderResource.getFile().isDirectory()) {
      
      File[] sss =  folderResource.getFile().listFiles();
      
      String hhh = "";
      
      /*
        for (Resource fileResource : folderResource.getFile().listFiles(File::isFile)) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(fileResource.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
                fileContents.add(content.toString());
            }
        }
        */
    }
    return fileContents;
    }
  
  
}
