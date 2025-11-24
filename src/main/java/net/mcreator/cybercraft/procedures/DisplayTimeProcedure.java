package net.mcreator.cybercraft.procedures;

import net.minecraft.world.level.LevelAccessor;

public class DisplayTimeProcedure {
	public static String execute(LevelAccessor world) {
		String updateTime = "";
		double time = 0;
		double hours = 0;
		double minutes = 0;
		double minuteMod = 0;
		double minuteDivide = 0;
		double standardHours = 0;
		time = (world.dayTime() + 6000) % 24000;
		hours = Math.floor(time / 1000);
		minuteMod = time % 1000;
		minuteDivide = minuteMod / 1000;
		minutes = Math.floor(minuteDivide * 60);
		standardHours = hours;
		if (hours == 0) {
			standardHours = 12;
		}
		if (hours > 12) {
			standardHours = hours - 12;
		}
		if (minutes < 10) {
			updateTime = new java.text.DecimalFormat("##").format(standardHours) + ":0" + new java.text.DecimalFormat("##").format(minutes);
		} else if (minutes == 10) {
			updateTime = new java.text.DecimalFormat("##").format(standardHours) + ":10";
		} else if (minutes == 60) {
			updateTime = new java.text.DecimalFormat("##").format(standardHours) + ":59";
		} else {
			updateTime = new java.text.DecimalFormat("##").format(standardHours) + ":" + new java.text.DecimalFormat("##").format(minutes);
		}
		if (hours >= 12) {
			updateTime = updateTime + " PM";
		} else {
			updateTime = updateTime + " AM";
		}
		return updateTime;
	}
}