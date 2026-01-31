package services;

import model.ComputeEngine;
import components.ComputeEngineForm;
import services.ComputeEngineConfigurator;

public class GpuConfiguratorDecorator
    implements ComputeEngineConfigurator {

    private final ComputeEngineConfigurator wrapped;

    public GpuConfiguratorDecorator(ComputeEngineConfigurator wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void configure(ComputeEngineForm form, ComputeEngine engine) {
        wrapped.configure(form, engine);

        if (engine.getGpuModel() != null) {
            form.enableGpu(engine.getGpuModel(), engine.getGpuCount());
        }
    }
}
