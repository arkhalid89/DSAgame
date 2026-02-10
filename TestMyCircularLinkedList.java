import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class TestMyCircularLinkedList {
	static String userName;

	public static void CLS() {
		System.out.print("\033[H\033[2J");
		System.out.flush();
		try {
			final String os = System.getProperty("os.name");
			System.out.println(os.contains("Windows"));
			if (os.contains("Windows")) {
				Runtime.getRuntime().exec("cls");
			} else {
				Runtime.getRuntime().exec("clear");
			}
		} catch (final Exception e) {
			e.printStackTrace();
		}
		top();
	}

	public static void top() {
		LocalDateTime myDateObj = LocalDateTime.now();
		DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		String formattedDate = myDateObj.format(myFormatObj);
		System.out.print(userName + "\t\t\t" + formattedDate + "\n");

	}

	/** Main method */
	public static void main(String[] args) {
		Scanner ReadObj = new Scanner(System.in);
		System.out.print("Enter your name : ");
		userName = ReadObj.nextLine();
		CLS();
		System.out.println("\t---Choose Difficulty---\n1.Easy\n2.Medium\n3.Difficult");
		boolean trueInput = false;
		String difficulty = "1";
		while (!trueInput) {
			difficulty = ReadObj.nextLine();
			if (difficulty.equals("1") || difficulty.equals("2") || difficulty.equals("3")) {
				trueInput = true;
			} else {
				System.out.println("Incorrect Choice");
			}
		}
		CLS();
		int words;
		Game<String> Stack1 = new Game<>();
		if (difficulty.equals("1")) {
			words = 3;
		} else if (difficulty.equals("2")) {
			words = 6;
		} else {
			words = 10;
		}
		System.out.println("\tYou will be given " + words
				+ " words and you have to remember them in ten seconds and retype them in the order.\nPress any key to start");
		ReadObj.nextLine();
		Stack1.GenerateRandomNumbers(words);
		Stack1.ReadFile();
		Timer timer = new Timer(true);
		TimerTask timertask = new TimerTask() {
			int time = 0;

			@Override
			public void run() {
				// if (time == 10) {
				// // timer.cancel();
				// // timer.purge();
				// return;
				// }
				CLS();
				Stack1.RandomWords.printWords();
				System.out.println("\n" + (time + 1));
				time++;
			}
		};
		timer.scheduleAtFixedRate(timertask, new Date(), 1 * 1000);
		try {
			Thread.sleep(9500);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		timer.cancel();

		CLS();
		System.out.println("Please type all the words in the order...");
		for (int i = 0; i < words; i++) {
			String word = ReadObj.nextLine();
			Stack1.GuessedWords.push(word);
		}
		CLS();
		System.out.println(
				"\t\tGAME ENDED\n  Your score is  : " + Stack1.scoreCount() + "\nPress any key to restart ...");
		ReadObj.nextLine();
		CLS();
		main(args);
		timer.purge();
		ReadObj.close();
	}

}