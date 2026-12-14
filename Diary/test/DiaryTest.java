import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DiaryTest {

    @Test
    public void testThatWhenTheDiaryWasCreatedItWasEmpty() {
        Diary diary = new Diary("Naafiu", "Ola123");

        Assertions.assertEquals(0, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanCreateEntry_WhenUnlocked() {
        Diary diary = new Diary("Naafiu", "Ola123");

        diary.createEntry("I wrote my first programming language", "Writing java as my first programming language");

        Assertions.assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanCreateMultipleEntries() {
        Diary diary = new Diary("Naafiu", "Ola123");

            diary.createEntry("I Wrote My First Programming Language", "Writing Java as my first programming language");
            diary.createEntry("My First Output on the Terminal", "Writing and executing my first Java code and displaying Hello World");
            diary.createEntry("My First Experience with Loops and Arrays", "Learning how to use loops to repeat arrays to store multiple values");

        Assertions.assertEquals(3, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanBeLocked() {
        Diary diary = new Diary("Naafiu", "Ola123");

        diary.lockDiary();

        Assertions.assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked_WithCorrectPassword() {
        Diary diary = new Diary("Naafiu", "Ola123");

        diary.lockDiary();
        diary.unlockDiary("Ola123");

        Assertions.assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryCannotBeUnlocked_WithIncorrectPassword() {
        Diary diary = new Diary("Naafiu", "Ola123");

        diary.lockDiary();
        diary.unlockDiary("wrongPassword");

        Assertions.assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanFindEntry_ById() {
        Diary diary = new Diary("Naafiu", "Ola123");

        diary.createEntry("Java", "Learning OOP");

        Entry entry = diary.findEntryById(1);

        Assertions.assertNotNull(entry);
        Assertions.assertEquals("Java", entry.getTitle());
        Assertions.assertEquals("Learning OOP", entry.getBody());
    }

    @Test
    public void testThatDiaryCanUpdateEntry() {
        Diary diary = new Diary("Naafiu", "Ola123");

        diary.createEntry("Java", "Learning OOP");

        diary.updateEntry(1, "Advanced Programming Concept in Java", "Layered Architecture");

        Entry updated = diary.findEntryById(1);

        Assertions.assertEquals("Advanced Programming Concept in Java", updated.getTitle());
        Assertions.assertEquals("Layered Architecture", updated.getBody());
    }
}