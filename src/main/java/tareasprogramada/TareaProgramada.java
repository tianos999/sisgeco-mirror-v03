package tareasprogramada;

import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author Pk
 */
public class TareaProgramada {

	static ScheduledExecutorService ses = Executors.newScheduledThreadPool(10);

	public static void anularSolicitud(final Long numSolicitud) {

		ses.schedule(new Runnable() {
			@Override
			public void run() {
				System.out.println("solicitu_tarea_programada: " + numSolicitud);
				System.out.println("fecha_programada: " + new Date());
			}
		}, 1, TimeUnit.MINUTES);
		ses.shutdown();
	}
}
