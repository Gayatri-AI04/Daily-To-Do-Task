package com.ReverseSring;

public class ReverseWord {

	public static void main(String[] args) {
		String name = "Hii I am Gayatri";
		String reverse = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			String[] b = name.split(" ");
			reverse = b[3] + " " + b[2] + " " + b[1] + " " + b[0];

		}
		System.out.println("Reverse : " + reverse);
	}

}
