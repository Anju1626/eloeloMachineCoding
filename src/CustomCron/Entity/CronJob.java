package CustomCron.Entity;

//CronJob --> thread with method run()

import java.util.Date;

public class CronJob {
    public Thread thread;
    public Date scheduledDate;     //might not required
}
