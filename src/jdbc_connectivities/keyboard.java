package jdbc_connectivities;

import java.util.Scanner;

public class keyboard {
	public static void main(String[] args) {
	String keys;
	do {
	displaykeys();
		Scanner src = new Scanner(System.in);
		keys = src.nextLine().trim();
	
	switch (keys) {
	case "esc" :
		System.out.println("esc");
		break;
	
	case "F1" :
		System.out.println("F1");
		break;
	case "F2" :
		System.out.println("F2");
		break;
	case "F3" :
		System.out.println("F3");
		break;
	case "F4" :
		System.out.println("F4");
		break;
	case "F5" :
		System.out.println("F5");
		break;
	case "F6" :
		System.out.println("F6");
		break;
	case "F7" :
		System.out.println("F7");
		break;
	case "F8" :
		System.out.println("F8");
		break;
	case "F9" :
		System.out.println("F9");
		break;
	case "F10" :
		System.out.println("F10");
		break;
	case "F11" :
		System.out.println("F11");
		break;
	case "F12" :
		System.out.println("F12");
		break;
	case "prt" :
		System.out.println("prt");
		break;
	case "delete" :
		System.out.println("delete");
		break;
	case "power" :
		System.out.println("power");
		break;
	case "~/`" :
		System.out.println("~/`");
		break;
	case "1" :
		System.out.println("!/1");
		break;
	case "2" :
		System.out.println("@/2");
		break;
	case "3" :
		System.out.println("#/3");
		break;
	case "4" :
		System.out.println("$/4");
		break;
	case "5" :
		System.out.println("%/5");
		break;
	case "6" :
		System.out.println("^/6");
		break;
	case "7" :
		System.out.println("&/7");
		break;
	case "8" :
		System.out.println("*/8");
		break;
	case "9" :
		System.out.println("(/9");
		break;
	case "0" :
		System.out.println(")/0");
		break;
	case "-" :
		System.out.println("_/-");
		break;
	case "=" :
		System.out.println("+/=");
		break;
	case "backspace" :
		System.out.println("backspace");
		break;
	case "tab" :
		System.out.println("tab");
		break;
	case "Q" :
		System.out.println("Q");
		break;
	case "W" :
		System.out.println("W");
		break;
	case "E" :
		System.out.println("E");
		break;
	case "R" :
		System.out.println("R");
		break;
	case "T" :
		System.out.println("T");
		break;
	case "Y" :
		System.out.println("Y");
		break;
	case "U" :
		System.out.println("U");
		break;
	case "I" :
		System.out.println("I");
		break;
	case "O" :
		System.out.println("O");
		break;
	case "P" :
		System.out.println("P");
		break;
	case "[" :
		System.out.println("{/[");
		break;
	case "]" :
		System.out.println("}/]");
		break;
	case "|" :
		System.out.println("|");
		break;
	case "CAP" :
		System.out.println("CAP");
		break;
	case "A" :
		System.out.println("A");
		break;
	case "S" :
		System.out.println("S");
		break;
	case "D" :
		System.out.println("D");
		break;
	case "F" :
		System.out.println("F");
		break;
	case "G" :
		System.out.println("G");
		break;
	case "H" :
		System.out.println("H");
		break;
	case "J" :
		System.out.println("J");
		break;
	case "K" :
		System.out.println("K");
		break;
	case "L" :
		System.out.println("LL");
		break;
	case ";" :
		System.out.println(":/;");
		break;
	case "'" :
		System.out.println("'");
		break;
	case "ENTER" :
		System.out.println("ENTER");
		break;
	case "shiftL" :
		System.out.println("shiftL");
		break;
	case "Z" :
		System.out.println("Z");
		break;
	case "X" :
		System.out.println("X");
		break;
	case "C" :
		System.out.println("C");
		break;
	case "V" :
		System.out.println("V");
		break;
	case "B" :
		System.out.println("B");
		break;
	case "N" :
		System.out.println("N");
		break;
	case "M" :
		System.out.println("M");
		break;
	case "," :
		System.out.println("</,");
		break;
	case "." :
		System.out.println(">/.");
		break;
	case "?" :
		System.out.println("?");
		break;
	case "shiftR" :
		System.out.println("shiftR");
		break;
	case "ctrlL" :
		System.out.println("ctrlL");
		break;
	case "fn" :
		System.out.println("fn");
		break;
	case "windows" :
		System.out.println("windows");
		break;
	case "alt" :
		System.out.println("alt");
		break;
	case "SPACE" :
		System.out.println(" ");
		break;
	case "alt_gr" :
		System.out.println("alt_gr");
		break;
	case "|2" :
		System.out.println("|2");
		break;
	case "ctrlR" :
		System.out.println("ctrlR");
		break;
	case "pgup" :
		System.out.println("pgup/home");
		break;
	case "top" :
		System.out.println("top");
		break;
	case "pgdn" :
		System.out.println("pgdn/end");
		break;
	case "left" :
		System.out.println("left");
		break;
	case "down" :
		System.out.println("down");
		break;
	case "right" :
		System.out.println("right");
		break;	
		
	default:
		throw new IllegalArgumentException("Unexpected value: " + keys);
	}
	} while (true);
	}

	private static void displaykeys() {
		System.out.println("enter key");
		System.out.println("\tesc");
		System.out.println("\tF1");
		System.out.println("\tF2");
		System.out.println("\tF3");
		System.out.println("\tF4");
		System.out.println("\tF5");
		System.out.println("\tF6");
		System.out.println("\tF7");
		System.out.println("\tF8");
		System.out.println("\tF9");
		System.out.println("\tF10");
		System.out.println("\tF11");
		System.out.println("\tF12");
		System.out.println("\tprl");
		System.out.println("\tdelete");
		System.out.println("\tpower");
		System.out.println("\t~/`");
		System.out.println("\t!/1");
		System.out.println("\t@/2");
		System.out.println("\t#/3");
		System.out.println("\t$/4");
		System.out.println("\t%/5");
		System.out.println("\t^/6");
		System.out.println("\t&/7");
		System.out.println("\t*/8");
		System.out.println("\t(/9");
		System.out.println("\t26.)/0");
		System.out.println("\t_/-");
		System.out.println("\t+/=");
		System.out.println("\tbackspace");
		System.out.println("\ttab");
		System.out.println("\tQ");
		System.out.println("\tW");
		System.out.println("\tE");
		System.out.println("\tR");
		System.out.println("\tT");
		System.out.println("\tY");
		System.out.println("\tU");
		System.out.println("\tI");
		System.out.println("\tO");
		System.out.println("\tP");
		System.out.println("\t{/[");
		System.out.println("\t}/]");
		System.out.println("\t|/");
		System.out.println("\tCAPS");
		System.out.println("\tA");
		System.out.println("\tS");
		System.out.println("\tD");
		System.out.println("\tF");
		System.out.println("\tG");
		System.out.println("\tH");
		System.out.println("\tJ");
		System.out.println("\tK");
		System.out.println("\tL");
		System.out.println("\t:/;");
		System.out.println("\t'");
		System.out.println("\tENTER");
		System.out.println("\tshiftL");
		System.out.println("\tZ");
		System.out.println("\tX");
		System.out.println("\tC");
		System.out.println("\tV");
		System.out.println("\tB");
		System.out.println("\tN");
		System.out.println("\tM");
		System.out.println("\t</,");
		System.out.println("\t>/.");
		System.out.println("\t?//");
		System.out.println("\tshiftR");
		System.out.println("\tCTRLL");
		System.out.println("\tfn");
		System.out.println("\tWINDOWS");
		System.out.println("\talt");
		System.out.println("\tSPACE");
		System.out.println("\talt_gr");
		System.out.println("\t|");
		System.out.println("\tCTRLR");
		System.out.println("\tpgup/home");
		System.out.println("\ttop");
		System.out.println("\tpgdn/end");
		System.out.println("\tleft");
		System.out.println("\tdown");
		System.out.println("\tright");
			
	}

}
