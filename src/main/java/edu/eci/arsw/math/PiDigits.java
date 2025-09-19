package edu.eci.arsw.math;

import java.util.ArrayList;

///  <summary>
///  An implementation of the Bailey-Borwein-Plouffe formula for calculating hexadecimal
///  digits of pi.
///  https://en.wikipedia.org/wiki/Bailey%E2%80%93Borwein%E2%80%93Plouffe_formula
///  *** Translated from C# code: https://github.com/mmoroney/DigitsOfPi ***
///  </summary>
public class PiDigits {
    
    /**
     * Returns a range of hexadecimal digits of pi.
     * @param start The starting location of the range.
     * @param count The number of digits to return
     * @return An array containing the hexadecimal digits.
     */
    public static byte[] getDigits(int start, int count, int n) {
        if (start < 0) {
            throw new RuntimeException("Invalid Interval");
        }

        if (count < 0) {
            throw new RuntimeException("Invalid Interval");
        }

        if (n>count){
            n = count;
        }

        int range = count/n;
        int lastRange = 0;
        lastRange = count%n;


        ArrayList<CalculateThread> list = new ArrayList<>();
        for (int i = 0; i<n ;i++){
            if (i-n!=1){
                CalculateThread calculateThread = new CalculateThread(start + i*range,range);
                list.add(calculateThread);
                calculateThread.start();
            }
            else {
                CalculateThread calculateThread = new CalculateThread(i*range,range+lastRange);
                list.add(calculateThread);
                calculateThread.start();
            }
        }

        for (int j = 0; j<n ;j++){
            try {
                list.get(j).join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        byte[] digits;
        ArrayList<Byte> temporal = new ArrayList();
        for (int k = 0; k<n ;k++){
            byte[] temp = list.get(k).getDigitsNew();
            for (int l=0; l<temp.length;l++){
                temporal.add(temp[l]);
            }
        }
        digits = new byte[temporal.size()];
        for (int i = 0; i<temporal.size();i++){
            digits[i] = temporal.get(i);
        }

        return digits;
    }
}
