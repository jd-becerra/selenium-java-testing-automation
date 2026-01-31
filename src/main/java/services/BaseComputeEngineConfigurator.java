package services;

import components.ComputeEngineForm;
import model.ComputeEngine;

public class BaseComputeEngineConfigurator implements ComputeEngineConfigurator{

    @Override
    public void configure(ComputeEngineForm form, ComputeEngine engine) {
        form.setNumberOfInstances(engine.getInstances());
        form.selectMachineSeries(engine.getMachineSeries());
        form.selectMachineType(engine.getMachineType());
        form.selectRegion(engine.getLocation());
    }
}
