package services;

import components.ComputeEngineForm;
import model.ComputeEngine;

/**
 * Base configurator that applies the core Compute Engine settings.
 *
 * The fields that have to be configured are: instance count,
 * machine series, machine type, and region.
 */
public class BaseComputeEngineConfigurator implements ComputeEngineConfigurator{

    /**
     * Configures the form with basic Compute Engine properties.
     *
     * @param form   Compute Engine form to configure
     * @param engine Compute Engine model containing base settings
     */
    @Override
    public void configure(ComputeEngineForm form, ComputeEngine engine) {
        form.setNumberOfInstances(engine.getInstances());
        form.selectMachineSeries(engine.getMachineSeries());
        form.selectMachineType(engine.getMachineType());
        form.selectRegion(engine.getLocation());
    }
}
