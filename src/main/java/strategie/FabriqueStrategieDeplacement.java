package strategie;

import static java.util.Arrays.stream;

import java.util.function.Supplier;

import enumerations.EModeDeplacement;

public enum FabriqueStrategieDeplacement {

    STANDARD(EModeDeplacement.STANDARD, DeplacementStandard::new),
    RAPIDE(EModeDeplacement.RAPIDE, DeplacementRapide::new);

    private final EModeDeplacement mode;
    private final Supplier<StrategieDeplacement> fabrique;

    FabriqueStrategieDeplacement(EModeDeplacement mode,
                                 Supplier<StrategieDeplacement> fabrique) {
        this.mode = mode;
        this.fabrique = fabrique;
    }

    public static FabriqueStrategieDeplacement of(EModeDeplacement mode) {
        return stream(values())
                .filter(entree -> entree.mode == mode)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Mode inconnu : " + mode));
    }

    public StrategieDeplacement creer() {
        return fabrique.get();
    }
}
