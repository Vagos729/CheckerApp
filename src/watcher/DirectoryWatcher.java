package watcher;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.concurrent.BlockingQueue;

import Model.FileEvent;

public class DirectoryWatcher implements Runnable {

    private final Path dir;
    private final BlockingQueue<FileEvent> queue;

    public DirectoryWatcher(Path dir, BlockingQueue<FileEvent> queue) {
        this.dir = dir;
        this.queue = queue;
    }

    @Override
    public void run() {
    	System.out.println(">>> Obserwuję katalog: " + dir);

        try (WatchService watchService = FileSystems.getDefault().newWatchService()) {

            dir.register(
                watchService,
                StandardWatchEventKinds.ENTRY_CREATE,
                StandardWatchEventKinds.ENTRY_DELETE,
                StandardWatchEventKinds.ENTRY_MODIFY
            );

            while (!Thread.currentThread().isInterrupted()) {
                WatchKey key = watchService.take();

                for (WatchEvent<?> event : key.pollEvents()) {
                    Path filePath = dir.resolve((Path) event.context());

                    FileEvent.Type type =
                        event.kind() == StandardWatchEventKinds.ENTRY_CREATE ? FileEvent.Type.CREATE :
                        event.kind() == StandardWatchEventKinds.ENTRY_DELETE ? FileEvent.Type.DELETE :
                        FileEvent.Type.MODIFY;

                    queue.put(new FileEvent(type, filePath));
                }
                key.reset();
            }
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
