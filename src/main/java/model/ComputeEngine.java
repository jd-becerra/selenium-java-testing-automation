package model;

/**
 * Data model representing configuration details for a
 * Google Cloud Compute Engine pricing calculation.
 *
 * This class acts as an immutable container for all
 * parameters required to configure a Compute Engine instance.
 */
public class ComputeEngine implements Cloneable{
    private final int instances;
    private final int gpuCount;
    private final String machineSeries;
    private final String machineType;
    private final String gpuModel;
    private final String location;
    private final String commitment;

    /**
     * Creates a ComputeEngine configuration with the specified parameters.
     *
     * @param instances Number of Compute Engine instances
     * @param gpuCount Number of GPUs attached to each instance
     * @param machineSeries Machine series selection
     * @param machineType Machine type selection
     * @param gpuModel GPU model selection
     * @param location Deployment location
     * @param commitment Commitment term
     */
    public ComputeEngine(
        int instances,
        int gpuCount,
        String machineSeries,
        String machineType,
        String gpuModel,
        String location,
        String commitment
    ) {
        this.instances = instances;
        this.gpuCount = gpuCount;
        this.machineSeries = machineSeries;
        this.machineType = machineType;
        this.gpuModel = gpuModel;
        this.location = location;
        this.commitment = commitment;
    }

    // Getters
    public int getInstances() { return instances; }
    public int getGpuCount() { return gpuCount; }
    public String getMachineSeries() { return machineSeries; }
    public String getMachineType() { return machineType; }
    public String getGpuModel() { return gpuModel; }
    public String getLocation() { return location; }
    public String getCommitment() { return commitment; }
}
