package ru.nsu.astakhov;

import java.util.List;

public record NontrivialDecomposition(
        String prefix,
        List<String> roots,
        String suffix
) {
}
