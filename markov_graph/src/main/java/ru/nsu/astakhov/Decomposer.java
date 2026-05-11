package ru.nsu.astakhov;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
public class Decomposer {
    private final Encoding encoding;

    public boolean isUniquelyDecodable() {
        Set<String> processedSuffixes = new HashSet<>();

        List<String> currentSuffixes = List.of("");

        while (!currentSuffixes.isEmpty()) {
            List<String> nextSuffixes = new ArrayList<>();
            for (String prefix : currentSuffixes) {
                for (String codeWord : encoding.words()) {
                    for (NontrivialDecomposition dec : decomposeWithPrefix(prefix, codeWord)) {
                        if (dec.suffix().isEmpty()) {
                            return false;
                        }

                        if (processedSuffixes.add(dec.suffix())) {
                            nextSuffixes.add(dec.suffix());
                        }
                    }
                }
            }
            currentSuffixes = nextSuffixes;
        }

        return true;
    }


    private List<NontrivialDecomposition> decomposeWithPrefix(String prefix, String codeWord) {
        List<NontrivialDecomposition> result = new ArrayList<>();
        if (!codeWord.startsWith(prefix)) {
            return result;
        }
        findDecompositions(codeWord.substring(prefix.length()), prefix, new ArrayList<>(), codeWord, result);
        return result;
    }

    private void findDecompositions(String remaining, String prefix, List<String> currentRoots, String originalCodeWord, List<NontrivialDecomposition> result) {
        boolean isWord = encoding.words().contains(remaining);
        boolean isPrefixOfOther = encoding.words().stream()
                .anyMatch(w -> !w.equals(originalCodeWord) && w.startsWith(remaining));

        if (!isWord && isPrefixOfOther) {
            NontrivialDecomposition decomp = new NontrivialDecomposition(prefix, new ArrayList<>(currentRoots), remaining);
            result.add(decomp);
        }

        for (String word : encoding.words()) {
            if (!word.isEmpty() && remaining.startsWith(word)) {

                if (word.equals(originalCodeWord)) {
                    continue;
                }

                currentRoots.add(word);
                findDecompositions(remaining.substring(word.length()), prefix, currentRoots, originalCodeWord, result);
                currentRoots.removeLast();
            }
        }
    }


}
