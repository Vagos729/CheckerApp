package processor;

import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.BlockingQueue;

import Model.FileEvent;

public class EventProcessor implements Runnable {

    private final BlockingQueue<FileEvent> queue;

    public EventProcessor(BlockingQueue<FileEvent> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                FileEvent event = queue.take();
                logEvent(event);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    private synchronized void logEvent(FileEvent event) {
        try (FileWriter writer = new FileWriter("events.log", true)) {
            writer.write(event.getTimestamp() + " | "
                    + event.getType() + " | "
                    + event.getPath() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
