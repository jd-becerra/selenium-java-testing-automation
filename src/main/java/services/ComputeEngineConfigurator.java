package services;

import components.ComputeEngineForm;
import model.ComputeEngine;


/**
 * Configurator interface for applying Compute Engine
 * configuration data to a form.
 *
 * Implementations map values from a {ComputeEngine}
 * model to the corresponding UI controls.
 */
public interface ComputeEngineConfigurator {
    /**
     * Applies Compute Engine configuration values to the form.
     *
     * @param form   Compute Engine form to configure
     * @param engine Compute Engine model containing configuration data
     */
    void configure(ComputeEngineForm form, ComputeEngine engine);
}
