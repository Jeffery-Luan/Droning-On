package drone.commandbatch;

/**
 * PriorityRequest

 * Inherits from the Command interface and defines a command request with priority.
 * Usually used for tasks that need to be executed according to priority.
 */
interface PriorityRequest extends Command {
    /**
     * Get the priority of the request.
     * <p>
     * The smaller the return value, the higher the priority of the request.
     *
     * @return the priority value of the request
     */
    int getRequestPriority();
}
