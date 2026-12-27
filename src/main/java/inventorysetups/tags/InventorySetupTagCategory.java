package inventorysetups.tags;

import lombok.Getter;
import net.runelite.api.gameval.SpriteID;

/**
 * @author OfficiallyToast 27/12/2026
 */

public enum InventorySetupTagCategory
{
	SLAYER("Slayer", SpriteID.Staticons2.SLAYER),
	BOSS("Boss", SpriteID.SideIcons.COMBAT),
	RAID("Raid", SpriteID.SideIcons.COMBAT),
	ACTIVITY("Activity", SpriteID.SideiconsInterface.MINIGAMES),
	SKILL("Skill", SpriteID.Staticons2.TOTAL);

	@Getter
	private final String name;
	@Getter
	private final int spriteId;

	InventorySetupTagCategory(String name, int spriteId)
	{
		this.name = name;
		this.spriteId = spriteId;
	}
}
