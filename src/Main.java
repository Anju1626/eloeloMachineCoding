//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       // Custom Cron Scheduler
        /*
        *   Entities:
        *  CronJob --> thread with method run()
        *
        *  QueueJob --> prioritized queue for jobs
        *
        *   CronTrigger --> cron expression
        *  Store the cron trigger in the database
        *
        *
        * when to queue:
        * next 5 minutes of the minute --> in the queue.
        * keep threshold on how many thread we create before queueing / limit queue size
        *
        * what about cron triggered in every 30 days?
        *
        *
        *
        * */
    }
}