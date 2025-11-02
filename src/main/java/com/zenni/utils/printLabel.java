package com.zenni.utils;

import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URISyntaxException;

//import com.sun.jna.Native;
//import com.sun.jna.win32.StdCallLibrary;
@Component
public class printLabel {
	public boolean printdenglu(String context, String printername) throws URISyntaxException {
		boolean result1 = false;
		ZplPrinter p = new ZplPrinter(printername);
		p.setText(context, 100, 160, 30, 30, 20, 1, 1, 22);
		String zpl = p.getZpl();
		result1 = p.print(zpl);
		p.resetZpl();
		return result1;

	}

	//

	public boolean printL(String p1, String p2, String p3, String p4, String p5, String p6, String p8,String palce,
						  String printername, int istype) throws URISyntaxException {
		System.out.println("p1:"+p1+" p2:"+p2+" p3:"+p3+" p4:"+p4+" p5:"+p5+" p6:"+p6+" place:"+palce);
		boolean result1 = false;
		ZplPrinter p = new ZplPrinter(printername);

		if (istype == 1) {

			if (!(p3 == null | "null".equalsIgnoreCase(p3) )) {
				p.setChar(p3, 140, 210, 20, 5);
				//p.setText(p3, 60, 210, 20, 10, 15, 1, 1, 22);
			}

			if (!(p4 == null | "null".equalsIgnoreCase(p4))) {
				// A
				p.setChar(p4, 540, 155, 40, 15);
			}
			if (!(p5 == null | "null".equalsIgnoreCase(p5))) {
				// R
				p.setChar(p5, 580, 155, 40, 20);
			}
			if (!(p6 == null | "null".equalsIgnoreCase(p6) )) {

				//p.printQRcode(p6, 80, 150, 3);
				p.printBarcode(p6, 160,250, 25, "N", "BY3");
				p.setChar(p6, 200, 280, 15, 10);
			}
			if (!(p8 == null | "null".equalsIgnoreCase(p8) )) {
				p.setChar(p8, 630, 40, 40, 20);
			}
			p.printBarcode(p1, 160, 30, 90, "N", "BY3");
			p.setText(p1, 160, 130, 30, 15, 15, 2, 2, 22);

			// East
			p.setText(p2, 150, 170, 25, 10, 15, 2, 2, 22);


			if (!palce.equals("1")) {
				p.setText(palce, 420, 155, 40, 15, 15, 1, 1, 22);
			}

			String zpl = p.getZpl();
			System.out.println(zpl);
			// System.out.println(oid+"---"+frame+"---"+peidui);
			//System.out.println(zpl);
			result1 = p.print(zpl);

		} else {
			// ----US only case Atgid

		}
		p.resetZpl();// ע��Ҫ����ϴεĴ�ӡ��Ϣ

		return result1;
	}

	public boolean printlLoginMessage(String message,String printername) throws URISyntaxException {
		boolean result1 = false;
		ZplPrinter p = new ZplPrinter(printername);
		p.setText(message, 150, 80, 100, 30, 30, 10, 10, 24);
		String zpl = p.getZpl();
		result1 = p.print(zpl);
		p.resetZpl();
		return result1;

	}

	public boolean printlErrorMessage(String message,String printername) throws URISyntaxException {
		boolean result1 = false;
		ZplPrinter p = new ZplPrinter(printername);
		p.setText(message, 150, 90, 70, 25, 25, 5, 5, 22);
		String zpl = p.getZpl();
		result1 = p.print(zpl);
		p.resetZpl();
		return result1;
	}



	public static byte[] readInputStream(InputStream inStream) throws Exception {
		ByteArrayOutputStream outStream = new ByteArrayOutputStream();
		byte[] buffer = new byte[1024];
		int len = 0;
		while ((len = inStream.read(buffer)) != -1) {
			outStream.write(buffer, 0, len);
		}
		inStream.close();
		return outStream.toByteArray();
	}
}
