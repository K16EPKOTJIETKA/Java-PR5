package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String testString = "TEStestaasddfsdf";
        //stateS(testString, 0);
        System.out.println(findTESTInString(testString));
    }

    static String findTESTInString(String str)
    {
        stateS(str, 0);
        int max = 0;
        for (int i = 0; i < statesResult.size(); i++) {
            if (statesResult.get(i) > max) {
                max = statesResult.get(i);
            }
        }
        switch (max) {
            case 0: 
                return "S"; 
                case 1:
                    return "1";
                    case 2:
                        return "2";
                        case 3:
                            return "3";
                            case 4:
                                return "F";


            default:
                return "S";
        }
    }

    static List<Integer> statesResult = new ArrayList<Integer>();

    static void stateS(String str, int index)
    {
        if(index == str.length())
        {
            return;
        }
        if ( index < str.length() && str.charAt(index) == 'T') {
            State1(str, index);
        }
        else
        {
            statesResult.add(0);
            //System.out.println("S");
            index++;
            stateS(str, index);

        }
    }

    static void State1(String str, int index)
    {
        int i = index + 1;
        if ( i < str.length() && str.charAt(i) == 'E') {
            State2(str, i);
        }
        else
        {
            statesResult.add(1);
            //System.out.println("1");
            stateS(str, i);
        }
    }

    static void State2(String str, int index)
    {
        int i = index + 1;
        if ( i < str.length() && str.charAt(i) == 'S') {
            State3(str, i);
        }
        else
        {
            statesResult.add(2);
            //System.out.println("2");
            stateS(str, i);
        }
    }
    static void State3(String str, int index)
    {
        int i = index + 1;
        if ( i< str.length() && str.charAt(index + 1) == 'T') {
            StateF();
        }
        else
        {
            statesResult.add(3);
            //System.out.println("3");
            stateS(str, i);
        }
    }
    static void StateF()
    {
        statesResult.add(4);
        //System.out.println("F");
    }
}