package services;

import model.ComputeEngine;
import components.ComputeEngineForm;

/**
 * Decorator configurator that applies GPU-related settings.
 *
 * This decorator enables and configures GPUs when GPU
 * configuration data is provided.
 */
public class GpuConfiguratorDecorator
    implements ComputeEngineConfigurator {

    private final ComputeEngineConfigurator wrapped;

    /**
     * Creates a GPU configurator wrapping another configurator.
     *
     * @param wrapped Base configurator to extend
     */
    public GpuConfiguratorDecorator(ComputeEngineConfigurator wrapped) {
        this.wrapped = wrapped;
    }

    /**
     * Applies base configuration and enables GPUs if specified.
     *
     * @param form   Compute Engine form to configure
     * @param engine Compute Engine model containing GPU settings
     */
    @Override
    public void configure(ComputeEngineForm form, ComputeEngine engine) {
        wrapped.configure(form, engine);

        if (engine.getGpuModel() != null) {
            form.enableGpu(engine.getGpuModel(), engine.getGpuCount());
        }
    }
}
