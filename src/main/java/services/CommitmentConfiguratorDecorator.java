package services;

import components.ComputeEngineForm;
import model.ComputeEngine;

public class CommitmentConfiguratorDecorator implements ComputeEngineConfigurator {

    private final ComputeEngineConfigurator wrapped;

    public CommitmentConfiguratorDecorator(ComputeEngineConfigurator wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void configure(ComputeEngineForm form, ComputeEngine engine) {
        wrapped.configure(form, engine);

        if (engine.getCommitment() != null) {
            form.selectCommitment(engine.getCommitment());
        }
    }
}
