package sympolTable;

import java.util.*;

public class SymbolTable {
    private final Map<String, Symbol> symbols = new HashMap<>();
    public final List<SymbolError> errors = new ArrayList<>();
    public final List<PropertyError> propertyErrors = new ArrayList<>();
    public final List<String> importedLibraries = new ArrayList<>();


    public void declare(String name, String type, int line, int col) {
        if (symbols.containsKey(name)) {
            Symbol existing = symbols.get(name);
            if (!existing.type.equals(type)) {
                errors.add(new SymbolError(
                        "❌ Variable '" + name + "' declared with conflicting types: '"
                                + existing.type + "' and '" + type + "'",
                        line,
                        col
                ));
            }
        } else {
            symbols.put(name, new Symbol(name, type));
        }
    }

    public void declareProperty(String name, String type, int line, int col) {
        if (symbols.containsKey(name)) {
            propertyErrors.add(new PropertyError(

                    "❌ Property '" + name + "' is declared more than once.",
                    line,
                    col
            ));
        } else {
            symbols.put(name, new Symbol(name, type));
        }
    }

    public void registerImport(String libName) {
        importedLibraries.add(libName);
    }
    public void checkComponentImport(boolean isComponentUsed, int line, int col) {
        if (isComponentUsed && !importedLibraries.contains("Component")) {
            errors.add(new SymbolError(
                    "❌ Missing import for 'Component'. You must import it from '@angular/core' before using @Component.",
                    line,
                    col
            ));
        }
    }
    public void checkCommonModuleUsage(List<String> usedImports, int line, int col) {
        if (usedImports.contains("CommonModule") && !importedLibraries.contains("CommonModule")) {
            errors.add(new SymbolError(
                    "❌ 'CommonModule' is used in @Component.imports but not imported from '@angular/common'.",
                    line,
                    col
            ));
        }
    }

    public boolean hasErrors() {
        return !errors.isEmpty() || !propertyErrors.isEmpty();
    }


    public void printErrors() {
        for (SymbolError error : errors) {
            System.out.println(error);
        }
    }

    public void printPropertyErrors() {
        for (PropertyError error : propertyErrors) {
            System.out.println(error);
        }
    }
}
