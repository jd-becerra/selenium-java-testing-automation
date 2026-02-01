package services;

import components.ComputeEngineForm;
import model.ComputeEngine;

/**
 * Decorator configurator that applies commitment-related settings.
 *
 * This decorator extends another configurator and conditionally
 * applies commitment options when present.
 */
public class CommitmentConfiguratorDecorator implements ComputeEngineConfigurator {

    private final ComputeEngineConfigurator wrapped;

    /**
     * Creates a commitment configurator wrapping another configurator.
     *
     * @param wrapped Base configurator to extend
     */
    public CommitmentConfiguratorDecorator(ComputeEngineConfigurator wrapped) {
        this.wrapped = wrapped;
    }

    /**
     * Applies base configuration and selects a commitment if defined.
     *
     * @param form   Compute Engine form to configure
     * @param engine Compute Engine model containing commitment data
     */
    @Override
    public void configure(ComputeEngineForm form, ComputeEngine engine) {
        wrapped.configure(form, engine);

        if (engine.getCommitment() != null) {
            form.selectCommitment(engine.getCommitment());
        }
    }
}
