package curriculum_1_18;

import java.util.Random;

public class Curriculum_1_18 {

	/*-------------------------------------------------------------------------------
	《問1》
	［概要］ 文字列と数値の表示処理
	［詳細］ 文字列と整数を受け取り、連結して表示する
	-------------------------------------------------------------------------------*/
	public static void printHello(String word, int version) {
		System.out.println(word + " " + version);
	}

	/*-------------------------------------------------------------------------------
	《問2》
	［概要］ 整数の乗算処理
	［詳細］ 2つの整数を受け取り、乗算結果を表示する
	-------------------------------------------------------------------------------*/
	public static void multiply(int a, int b) {
		System.out.println(a * b);
	}

	/*-------------------------------------------------------------------------------
	《問3》
	［概要］ 配列要素の表示処理
	［詳細］ 整数配列を受け取り、要素を順番に表示する
	-------------------------------------------------------------------------------*/
	public static void printArray(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
	}

	/*-------------------------------------------------------------------------------
	《問4》
	［概要］ 小数の和算処理
	［詳細］ 2つの小数を受け取り、加算結果を表示する
	-------------------------------------------------------------------------------*/
	public static void multiply(double a, double b) {
		System.out.println(a + b);
	}

	/*-------------------------------------------------------------------------------
	《問5》
	［概要］ ランダム配列生成処理
	［詳細］ 指定回数分1～100の乱数を配列に格納して表示し、返却する
	-------------------------------------------------------------------------------*/
	public static int[] makeRandomArray(int count) {
		Random rand = new Random();
		int[] numbers = new int[count];

		for (int i = 0; i < numbers.length; i++) {
			int value = rand.nextInt(100) + 1;
			numbers[i] = value;
			System.out.println(value);
		}
		return numbers;
	}

	/*-------------------------------------------------------------------------------
	《問6》
	［概要］ 平均値算出処理
	［詳細］ 整数配列を受け取り、平均値を小数で算出し、表示して返却する
	-------------------------------------------------------------------------------*/
	public static double calcAverage(int[] array) {
		int sum = 0;
		for (int i = 0; i < array.length; i++) {
			sum += array[i];
		}
		double avg = (double) sum / array.length;
		System.out.println(avg);
		return avg;
	}

	/*-------------------------------------------------------------------------------
	《問7》
	［概要］ 平均値判定処理
	［詳細］ 平均値が50以上かを判定し、結果を表示して返却する
	-------------------------------------------------------------------------------*/
	public static boolean isAverageOver50(double avg) {
		boolean result = avg >= 50;
		System.out.println(result);
		return result;
	}

	/*-------------------------------------------------------------------------------
	《問8》
	［概要］ メイン処理
	［詳細］ 各設問で作成したメソッドを順番に呼び出す
	-------------------------------------------------------------------------------*/
	public static void main(String[] args) {

		printHello("Hello JavaSE", 11);

		multiply(6, 7);

		int[] sample = { 10, 20, 30 };
		printArray(sample);

		multiply(2.5, 3.5);

		int[] randoms = makeRandomArray(5);
		double avg = calcAverage(randoms);
		isAverageOver50(avg);
	}
}
