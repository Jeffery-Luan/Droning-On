package drone.commandbatch;

/**
 * Command interface

 * Defines the unified execution method that all command classes should implement.
 * By implementing this interface, all specific command classes can be processed and executed uniformly.
 */
public interface Command {
    /**
     * Execute specific commands or tasks.
     */
    void execute();
}
