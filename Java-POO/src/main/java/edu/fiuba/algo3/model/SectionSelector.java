package edu.fiuba.algo3.model;

import edu.fiuba.algo3.model.Section.Section;

import java.util.List;

public interface SectionSelector {
    Section select(List<Section> options);
}

