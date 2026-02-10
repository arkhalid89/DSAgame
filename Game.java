import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Game<E> extends Stack<E> {
    Stack<Integer> RandomNumbers = new Stack<>();
    Stack<String> RandomWords = new Stack<>();
    Stack<String> GuessedWords = new Stack<>();

    Game() {
    }

    public void GenerateRandomNumbers(int num) {
        int count = 0;
        while (count < num) {
            int random_int = (int) Math.floor(Math.random() * (500 - 0 + 1) + 0);
            RandomNumbers.push(random_int);
            count++;
        }
    }

    public void ReadFile() {
        int count = 0;
        try {
            File fileObj = new File("Dictionary.txt");
            Scanner Reader = new Scanner(fileObj);
            while (Reader.hasNextLine()) {
                String data = Reader.nextLine();
                if (RandomNumbers.find(count)) {
                    RandomWords.push(data);
                }
                count++;
            }
            Reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    public int scoreCount() {
        int score = 0;
        Node<String> tmp1 = RandomWords.current;
        Node<String> tmp2 = GuessedWords.current;
        while (tmp1 != null) {
            if (tmp1.element.equals(tmp2.element.toString().toLowerCase())) {
                score++;
            }
            tmp1 = tmp1.next;
            tmp2 = tmp2.next;
        }
        return score;
    }

}
