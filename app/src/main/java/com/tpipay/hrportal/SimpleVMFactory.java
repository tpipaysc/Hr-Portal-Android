package com.tpipay.hrportal;

import androidx.lifecycle.ViewModelProvider;

public class SimpleVMFactory<T extends androidx.lifecycle.ViewModel>
        implements ViewModelProvider.Factory {

    private final T viewModel;

    public SimpleVMFactory(T viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <V extends androidx.lifecycle.ViewModel> V create(Class<V> modelClass) {
        return (V) viewModel;
    }
}
