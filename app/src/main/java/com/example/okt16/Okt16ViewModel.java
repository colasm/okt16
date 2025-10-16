package com.example.okt16;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class Okt16ViewModel extends ViewModel {
    /*private int counter;
    public int getCounter() {
        return counter;
    }
    public void setCounter(int counter) {
        this.counter = counter;
    }*/

    private MutableLiveData<Integer> counter = new MutableLiveData<>(0);

    public MutableLiveData<Integer> getCounter() {
        return counter;
    }
    public void setCounter(int counter) {
        this.counter.setValue(counter);
    }



}
