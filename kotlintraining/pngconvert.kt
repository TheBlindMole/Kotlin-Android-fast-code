// kotlin to convert image using bitmap 


//if you want to use java and test the code: 
//import java.awt.image.BufferedImage
//import java.io.File
//import javax.imageio.ImageIO


import android.graphics.Bitmap
import android.graphics.BitmapFactory
import java.io.File
import java.io.FileOutputStream

fun convertimageFormat(
    inputFile: File,
    outputFile: File,
    format: Bitmap.CompressFormat,
    quality: Int = 90
): Boolean {
    val bitmap: Bitmap = BitmapFactory.decodeFile(inputFile.absolutePath) ?: return false

    return try {
        FileOutputStream(outputFile).use { out ->
            bitmap.compress(format, quality, out)
        }
        true
    } catch (e: Exception) {
        e.printStackTrace()
        false
    } finally {
        bitmap.recycle()
    }
}
