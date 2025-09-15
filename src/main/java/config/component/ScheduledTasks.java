package config.component;

import java.util.concurrent.TimeUnit;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import servicio.asyncService.AsyncServiceProcesarAvanceLecturas;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;

@EnableAsync
@EnableScheduling
public class ScheduledTasks {
  
  @Autowired
  private AsyncServiceProcesarAvanceLecturas asyncService01;
  
  @Async
  @Scheduled(fixedDelay = 30, timeUnit = TimeUnit.SECONDS)
  public void runTaskProcesarAvanceLecturas() {
    asyncService01.executeAsyncTaskExcelEnqueueProcess();
  }
  
}
