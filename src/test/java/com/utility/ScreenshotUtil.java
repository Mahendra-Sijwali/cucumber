package com.utility;

import com.setup.BaseSteps;

public class ScreenshotUtil {
	public static String take(String name) {
		return BaseSteps.takeScreenshot(name);
	}
}
