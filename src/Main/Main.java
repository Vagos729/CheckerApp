package Main;

import watcher.DirectoryWatcher;
import processor.EventProcessor;
import Model.FileEvent;
import ui.ConsoleUI;
import java.nio.file.Path;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

    	System.out.println(">>> Program FileMonitorApp uruchomiony");
    	
        BlockingQueue<FileEvent> queue = new LinkedBlockingQueue<>();
        ExecutorService executor = Executors.newFixedThreadPool(4);

        executor.submit(new DirectoryWatcher(Path.of("C:\\Users\\Vagos\\Desktop\\test"), queue));
        executor.submit(new DirectoryWatcher(Path.of("C:\\Users\\Vagos\\Desktop\\test2"), queue));
        executor.submit(new EventProcessor(queue));
        executor.submit(new ConsoleUI(queue));

        Runtime.getRuntime().addShutdownHook(new Thread(executor::shutdownNow));
    }
}

