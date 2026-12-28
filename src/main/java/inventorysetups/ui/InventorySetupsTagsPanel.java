package inventorysetups.ui;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GraphicsConfiguration;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTextField;
import javax.swing.ListCellRenderer;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import inventorysetups.InventorySetup;
import inventorysetups.InventorySetupsItem;
import inventorysetups.InventorySetupsPlugin;
import inventorysetups.tags.InventorySetupTag;
import net.runelite.client.game.ItemManager;

class InventorySetupsTagsPanel extends InventorySetupsContainerPanel
{
	private JPanel badgePanel;
	private JTextField addNewTagTextField;
	private JPopupMenu addNewTagPopup;
	private JList<InventorySetupTag> addNewTagList;
	private DefaultListModel<InventorySetupTag> addNewTagListModel;

	InventorySetupsTagsPanel(ItemManager itemManager, InventorySetupsPlugin plugin)
	{
		super(itemManager, plugin, "Tags");
	}

	private void updateTagPopupList()
	{
		if (plugin.getCurrentSelectedSetup() == null)
		{
			return;
		}
		if (!addNewTagTextField.isShowing())
		{
			// No point doing the popup if somehow the textField is offscreen
			return;
		}
		ArrayList<InventorySetupTag> matches = InventorySetupTag.findMatchingTags(addNewTagTextField.getText(), InventorySetupTag.getTags(plugin.getCurrentSelectedSetup().getTagIds()));
		if (matches.size() == 0)
		{
			// Hides the popup because there are no elements
			addNewTagPopup.setVisible(false);
		}
		else
		{
			addNewTagListModel.removeAllElements();
			addNewTagListModel.addAll(matches.subList(0, Math.min(matches.size(), 8)));
			// Now we have added the matches, check if the popup should appear above the textbox or below it
			// On a freshly opened setup the popup is near the bottom and will try to fit below the textbox
			// only to hit the bottom of the screen, causing it to overlap the text field!
			int preferredHeight = addNewTagPopup.getPreferredSize().height;
			int textboxYPosition = addNewTagTextField.getLocationOnScreen().y;
			int textboxHeight = addNewTagTextField.getHeight();
			GraphicsConfiguration graphicsConfig = addNewTagTextField.getGraphicsConfiguration();
			int bottomOfScreen = graphicsConfig.getBounds().y + graphicsConfig.getBounds().height;
			int heightOfTaskbar = Toolkit.getDefaultToolkit().getScreenInsets(addNewTagTextField.getGraphicsConfiguration()).bottom;
			int spaceBelowTextField = bottomOfScreen - heightOfTaskbar - textboxYPosition - textboxHeight;
			boolean popupBelow = spaceBelowTextField >= preferredHeight;
			// Show the popup menu either above touching the top, or below touching the bottom
			addNewTagPopup.show(addNewTagTextField, 0, popupBelow ? textboxHeight : -preferredHeight);
			// Redoes the layout of the popup
			addNewTagPopup.pack();
		}
	}

	@Override
	public void setupContainerPanel(JPanel containerSlotsPanel)
	{
		containerSlotsPanel.setLayout(new BorderLayout(0, 4));
		GridLayout layout = new GridLayout(0, 1);
		layout.setVgap(2);
		badgePanel = new JPanel();
		badgePanel.setLayout(layout);
		addNewTagTextField = new JTextField();
		addNewTagTextField.setPreferredSize(new Dimension(InventorySetupsTagBadge.BADGE_WIDTH, 24));
		addNewTagTextField.putClientProperty("JTextField.placeholderText", "Add new tag");
		addNewTagPopup = new JPopupMenu();
		addNewTagListModel = new DefaultListModel<InventorySetupTag>();
		addNewTagList = new JList<InventorySetupTag>(addNewTagListModel);
		addNewTagList.setCellRenderer(new ListCellRenderer<InventorySetupTag>()
		{
			@Override
			public Component getListCellRendererComponent(JList<? extends InventorySetupTag> list, InventorySetupTag value, int index,
					boolean isSelected, boolean cellHasFocus)
			{
				return InventorySetupsTagBadge.createFullLabel(value, plugin);
			}
		});
		addNewTagList.addMouseListener(new MouseAdapter()
		{
			@Override
			public void mouseReleased(MouseEvent e)
			{
				if (!SwingUtilities.isLeftMouseButton(e)) return;
				// Find the index that was clicked on
				int index = addNewTagList.locationToIndex(e.getPoint());
				if (index == -1) return; // Ignore a bad click
				plugin.addTagToSetup(addNewTagListModel.get(index).getId());
				addNewTagTextField.setText("");
			}
		});
		addNewTagPopup.setFocusable(false);
		addNewTagList.setFocusable(false);
		addNewTagTextField.getDocument().addDocumentListener(new DocumentListener()
		{
			@Override
			public void insertUpdate(DocumentEvent e)
			{
				updateTagPopupList();
			}

			@Override
			public void removeUpdate(DocumentEvent e)
			{
				updateTagPopupList();
			}

			@Override
			public void changedUpdate(DocumentEvent e)
			{
				updateTagPopupList();
			}
		});
		addNewTagTextField.addFocusListener(new FocusListener()
		{
			@Override
			public void focusGained(FocusEvent e)
			{
				updateTagPopupList();
			}

			@Override
			public void focusLost(FocusEvent e)
			{
				addNewTagPopup.setVisible(false);
			}
		});
		addNewTagPopup.add(addNewTagList);
		getContainerSlotsPanel().add(badgePanel, BorderLayout.CENTER);
		getContainerSlotsPanel().add(addNewTagTextField, BorderLayout.SOUTH);
	}

	@Override
	public void updatePanelWithSetupInformation(InventorySetup setup)
	{
		badgePanel.removeAll();
		for (InventorySetupTag tag : InventorySetupTag.getTags(setup.getTagIds()))
		{
			InventorySetupsTagBadge badge = InventorySetupsTagBadge.createFullLabel(tag, plugin);
			JPopupMenu badgeMenu = new JPopupMenu();
			JMenuItem moveToTop = new JMenuItem("Move Tag to Top");
			JMenuItem removeTag = new JMenuItem("Remove Tag");
			moveToTop.addActionListener(e -> plugin.moveTagToTopInSetup(tag.getId()));
			removeTag.addActionListener(e -> plugin.removeTagFromSetup(tag.getId()));
			badgeMenu.add(moveToTop);
			badgeMenu.add(removeTag);
			badge.setComponentPopupMenu(badgeMenu);
			badgePanel.add(badge);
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