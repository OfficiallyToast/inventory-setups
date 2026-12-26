package inventorysetups.tags;

import lombok.Getter;

/**
 * @author OfficiallyToast 27/12/2026
 */

public enum InventorySetupTagCategory
{
	SLAYER("Slayer"),
	BOSS("Boss"),
	RAID("Raid"),
	ACTIVITY("Activity"),
	SKILL("Skill");

	@Getter
	private final String name;

	InventorySetupTagCategory(String name)
	{
		this.name = name;
	}
}
