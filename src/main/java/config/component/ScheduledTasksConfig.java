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
public class ScheduledTasksConfig {
  
  @Autowired
  private AsyncServiceProcesarAvanceLecturas asyncService01;
  
  @Async
  @Scheduled(fixedDelay = 30, timeUnit = TimeUnit.SECONDS)
  public void scheduledTaskEnqueueProcesarAvanceLecturas() {
    asyncService01.executeAsyncTaskExcelEnqueue();
  }
  
  @Async
  @Scheduled(fixedDelay = 1, timeUnit = TimeUnit.MINUTES)
  public void scheduledTaskProcessingProcesarAvanceLecturas() {
    asyncService01.executeAsyncTaskExcelProcessing();
  }
}
