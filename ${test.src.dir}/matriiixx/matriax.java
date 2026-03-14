/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Student
 */
package matriiixx;
public class matriax {
    public static void main(String[] args) {
        //формирование двумерного массива в консоль
int[][] array = new int[4][3];

array[0][0] = 1;
array[0][1] = 2;
array[0][2] = 5;

array[1][0] = 6;
array[1][1] = 2;
array[1][2] = 1;

array[2][0] = 0;
array[2][1] = 0;
array[2][2] = 998;

array[3][0] = 0;
array[3][1] = 0;
array[3][2] = 0;

//вывод двумерного массива в консоль
//print - после вывода элемента КУРСОР на следующую строку
// НЕ ПЕРЕВОДИТСЯ

for (int i = 0; i < array.length; i++) {
	for (int j = 0; j < array.length; j++) {
		System.out.print(array[i][j] + "\t");
}
System.out.println();
            }
        }

    }


