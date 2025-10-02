package com.example.legacy;

class AveLegacy {
    public void volar() { System.out.println("Volando"); }
}

class PinguinoLegacy extends AveLegacy {
    @Override
    public void volar() {
        throw new UnsupportedOperationException("Los pinguinos no vuelan");
    }
}
