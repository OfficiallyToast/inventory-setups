package inventorysetups.ui;

import java.awt.GridLayout;
import java.util.List;

import javax.swing.JPanel;

import inventorysetups.InventorySetup;
import inventorysetups.InventorySetupsItem;
import inventorysetups.InventorySetupsPlugin;
import inventorysetups.tags.InventorySetupTag;
import net.runelite.client.game.ItemManager;

class InventorySetupsTagsPanel extends InventorySetupsContainerPanel
{
	InventorySetupsTagsPanel(ItemManager itemManager, InventorySetupsPlugin plugin)
	{
		super(itemManager, plugin, "Tags");
	}

	@Override
	public void setupContainerPanel(JPanel containerSlotsPanel)
	{
		GridLayout layout = new GridLayout(0, 1);
		layout.setVgap(2);
		containerSlotsPanel.setLayout(layout);
	}

	@Override
	public void updatePanelWithSetupInformation(InventorySetup setup)
	{
		getContainerSlotsPanel().removeAll();
		for (int tagIndex : setup.getTagIds())
			{
			InventorySetupTag tag = InventorySetupTag.getTag(tagIndex);
			if (tag != null) // Skip unrecognised tags
			{
				InventorySetupsTagBadge badge = new InventorySetupsTagBadge(tag);
				getContainerSlotsPanel().add(badge);
			}
		}
		revalidate();
		repaint();
	}

	@Override
	public boolean isStackCompareForSlotAllowed(int id)
	{
		return false;
	}

	@Override
	public void highlightSlots(List<InventorySetupsItem> currContainer, InventorySetup inventorySetup)
	{
	}

	@Override
	public void resetSlotColors()
	{
	}
}