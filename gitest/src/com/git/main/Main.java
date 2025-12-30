package com.git.main;

import com.git.controller.gitController;

public class Main {
	public static void main(String[] args) {
		System.out.println("aaaa");
		int a = 10;
		int b = 20;
		new gitController().calc(a, b);
		new gitController().calc2(a, b);
	}
}
