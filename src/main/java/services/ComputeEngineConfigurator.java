package services;

import components.ComputeEngineForm;
import model.ComputeEngine;

public interface ComputeEngineConfigurator {
    void configure(ComputeEngineForm form, ComputeEngine engine);
}
