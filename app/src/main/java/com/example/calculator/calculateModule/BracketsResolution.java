package com.example.calculator.calculateModule;

import java.util.Stack;

class BracketsResolution {

    public String openBrackets(String excerpt) {
        validation(excerpt);

        while (excerpt.contains("(") && excerpt.contains(")")) {

            int[] indexBrackets = indexBrackets(excerpt);
            excerpt = replaceBrackets(excerpt, indexBrackets);
        }

        return excerpt;
    }

    private void validation(String excerpt) {
        Stack<Character> brackets = new Stack<>();
        for (char c : excerpt.toCharArray()) {
            if (c == '(') {
                brackets.add(c);
            } else if (c == ')') {
                if (!brackets.empty()) {
                    brackets.pop();
                } else {
                    brackets.add(c);
                    //break;
                }
            }
        }

        if (!brackets.empty()) {
            throw new IllegalArgumentException("Invalid format!");
        }
    }

    // finds the opening and closing parenthesis,
    // if there is no opening parenthesis then 0 will be processed in the loop and not -1
    private int[] indexBrackets(String excerpt) {

        int indexFirst = excerpt.indexOf('(');
        int indexLast = -1;

        for (int i = indexFirst + 1; i < excerpt.length(); i++) {
            if (excerpt.charAt(i) == '(')
                indexFirst = i;
            if (excerpt.charAt(i) == ')') {
                indexLast = i;
                break;
            }
        }

        return new int[]{indexFirst, indexLast};
    }

    //replaces the parentheses expression with the calculated result, unary plus and minus are also handled
    private String replaceBrackets(String excerpt, int[] indexBrackets) {
        //TODO: UPDATE (REPLACE String ON StringBuilder)!!!
        String startExcerpt = excerpt.substring(0, indexBrackets[0]);
        String expression = excerpt.substring(indexBrackets[0] + 1, indexBrackets[1]);
        String endExcerpt = excerpt.substring(indexBrackets[1] + 1);

        double result = TokenConvert.convertVariables(expression);
        int reverseStepDigitOrOperator = 2;

        if (indexBrackets[0] - reverseStepDigitOrOperator >= 0 && result < 0) {
            if (excerpt.charAt(indexBrackets[0] - 1) == '+' && !Character.isDigit(excerpt.charAt(indexBrackets[0] - reverseStepDigitOrOperator)))
                excerpt = (startExcerpt + (result * -1.0) + endExcerpt).trim();
            else
                excerpt = (startExcerpt + result + endExcerpt).trim();

        } else
            excerpt = (startExcerpt + result + endExcerpt).trim();

        return excerpt;
    }

}
