package com.rafli.smartfruitstore;

import java.io.Serializable;

public class Etalase implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String namaArea;
    private int kapasitasKilo;

    public Etalase(String namaArea, int kapasitasKilo) {
        this.namaArea = namaArea;
        this.kapasitasKilo = kapasitasKilo;
    }

    public void nyalakanPendingin() {
        System.out.println("-> [" + namaArea + "] Mesin pendingin menyala. Kapasitas: " + kapasitasKilo + " kg.");
    }
}