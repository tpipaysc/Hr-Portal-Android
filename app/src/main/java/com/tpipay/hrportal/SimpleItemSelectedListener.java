package com.tpipay.hrportal;

import android.view.View;
import android.widget.AdapterView;

public abstract class SimpleItemSelectedListener
        implements AdapterView.OnItemSelectedListener {

    private boolean first = true;

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
        if (first) {
            first = false;
            return;
        }
        onItemSelected();
    }

    public abstract void onItemSelected();

    @Override
    public void onNothingSelected(AdapterView<?> parent) {}
}


