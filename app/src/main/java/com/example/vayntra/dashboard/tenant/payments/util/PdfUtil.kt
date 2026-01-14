package com.example.vayntra.dashboard.tenant.payments.util

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import java.io.File
import java.io.FileOutputStream

object PdfUtil {

    fun generateRentReceipt(
        context: Context,
        month: String,
        paidOn: String,
        amount: Int
    ): File {

        val pdf = PdfDocument()
        val paint = Paint()

        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdf.startPage(pageInfo)
        val canvas = page.canvas

        paint.textSize = 18f
        paint.isFakeBoldText = true
        canvas.drawText("VAYNTRA – RENT RECEIPT", 150f, 80f, paint)

        paint.isFakeBoldText = false
        paint.textSize = 14f

        canvas.drawText("Month: $month", 80f, 160f, paint)
        canvas.drawText("Paid On: $paidOn", 80f, 200f, paint)
        canvas.drawText("Amount Paid: ₹$amount", 80f, 240f, paint)

        canvas.drawText("Status: PAID", 80f, 300f, paint)
        canvas.drawText("Thank you for staying with Vayntra.", 80f, 360f, paint)

        pdf.finishPage(page)

        val dir = File(
            context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS),
            "RentReceipts"
        )

        if (!dir.exists()) dir.mkdirs()

        val file = File(dir, "RentReceipt_$month.pdf")

        pdf.writeTo(FileOutputStream(file))
        pdf.close()

        return file
    }
}
