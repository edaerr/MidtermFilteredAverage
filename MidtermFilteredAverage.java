import java.I.O.file;
import java.I.O.FileNotFoundException;
import java.util.Scanner;

public class MidtermFilteredAverage
{
    public static void main(String[] args)

}

        String filePath = "midterm_scores.txt"; 
        try {
            // First, we will open the file.
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);
            int sum = 0;
            int count = 0;
            
            // We will read each score from the file.
            while (scanner.hasNextInt()) {
                int score = scanner.nextInt();
                /




                if (score % 7 == 0) {
                    sum += score; // Add the score to the sum.
                    count++; // Increment the count of valid scores.
                }
            }
            scanner.close(); // Close the scanner to free resources.

            Your method should calculate and return the average of all numbers in the text file that are exactly divisible by the divisor. Do not include the divisor itself in the average calculation.
try:
        with open(dosya_adi, 'r') as f:
            for satir in f:
                # Satırdaki her bir kelimeyi sayıya çevirmeyi dene
                sayilar = satir.split()
                for s in sayilar:
                    sayi = float(s)
                    
                    # Sayı bölene tam bölünüyor mu ve bölenin kendisine eşit değil mi?
                    if sayi % bolen == 0 and sayi != bolen:
                        toplam += sayi
                        adet += 1
        
        return toplam / adet if adet > 0 else 0
        
    except FileNotFoundError:
        return "Dosya bulunamadı."
    except ValueError:
        return "Dosyada geçersiz karakterler var."