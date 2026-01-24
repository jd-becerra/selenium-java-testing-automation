package model;

public class ComputeEngine {
    private final int instances;
    private final int gpuCount;
    private final String machineSeries;
    private final String machineType;
    private final String gpuModel;
    private final String location;
    private final String commitment;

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
