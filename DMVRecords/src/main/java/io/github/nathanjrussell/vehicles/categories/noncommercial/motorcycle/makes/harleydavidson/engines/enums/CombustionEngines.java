package io.github.nathanjrussell.vehicles.categories.noncommercial.motorcycle.makes.harleydavidson.engines.enums;

import io.github.nathanjrussell.vehicles.categories.noncommercial.motorcycle.makes.harleydavidson.engines.CombustionEngine;
import io.github.nathanjrussell.vehicles.categories.noncommercial.motorcycle.makes.harleydavidson.engines.interfaces.ICombustionEngine;

public enum CombustionEngines implements ICombustionEngine {
    //something is missing here

    //something is missing here

    CombustionEngines(String modelName,int powerOutput, int numCylinders, int displacement) {
        this.modelName = modelName;
        this.engine = new CombustionEngine(powerOutput, numCylinders, displacement);
    }

    //some getters are missing here

    public String toString() { return toString(0);}

    public String toString(int indent) {
        StringBuilder sb = new StringBuilder();
        String tabs = "\t".repeat(indent);
        sb.append(tabs).append("Engine Model: ").append(engineModel()).append("\n");
        sb.append(engine.toString(indent +1));
        return sb.toString();
    }

}
