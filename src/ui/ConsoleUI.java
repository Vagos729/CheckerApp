package ui;

import java.util.concurrent.BlockingQueue;

import Model.FileEvent;

public class ConsoleUI implements Runnable {

    private final BlockingQueue<FileEvent> queue;

    public ConsoleUI(BlockingQueue<FileEvent> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                FileEvent event = queue.take();
                System.out.printf("[%s] %s -> %s%n",
                        event.getTimestamp(),
                        event.getType(),
                        event.getPath());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
