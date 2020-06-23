package model.world_state;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.google.common.base.Optional;

import javafx.util.Pair;
import model.word.Word;
import model.word.WordImpl;

public class WorldTest {


    @Test
    public void testAddWordsToTheSet() {
        final World world = new WorldImpl();
        assertTrue(world.isOver());
       try {
             world.addWords();
        } catch (IllegalArgumentException e) {
            //lancia eccezione quindi si rompe!
            throw new IllegalArgumentException();
        }
       assertFalse(world.isOver()); 
       
       
       
        try {
            world.currentActiveWord();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
        List<Word> list = new LinkedList<>();
        for (Word i : world.getWordSet()) {
            list.add(i);
        }
        //riga 29 rotta anche qui rotto
        list.get(0).setActive(true);
        try {
            world.currentActiveWord();
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
        asserEquals(list.get(0).setActive(true),world.currentActiveWord());
        world.changeActive();
        assertFalse(world.isOver()); 
        world.resetSet();
        assertTrue(world.isOver());
        world.addWords();

    }
}


