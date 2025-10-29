package nhan2so;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class Nhan2So {
	private int num1;
	private int num2;


	public int nhan2So() {
		return num1 * num2;
	}
	
	public int nhan2So(int num1, int num2) {
		return num1 * num2;
	}
}
