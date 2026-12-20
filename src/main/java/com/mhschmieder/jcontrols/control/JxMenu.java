/*
 * MIT License
 *
 * Copyright (c) 2020, 2027 Mark Schmieder. All rights reserved.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 *
 * This file is part of the jcontrols Library
 *
 * You should have received a copy of the MIT License along with the jcontrols
 * Library. If not, see <https://opensource.org/licenses/MIT>.
 *
 * Project: https://github.com/mhschmieder/jcontrols
 */
package com.mhschmieder.jcontrols.control;

import com.mhschmieder.jcommons.util.ClientProperties;
import com.mhschmieder.jcommons.util.GlobalUtilities;
import com.mhschmieder.jcommons.util.SystemType;

import java.io.Serial;
import java.util.ResourceBundle;

import javax.swing.JMenu;

public class JxMenu extends JMenu {

    /**
     *
     */
    @Serial
    private static final long serialVersionUID = -4_966_855_058_902_105_917L;

    // Cache the Client Properties (System Type, Locale, etc.).
    protected ClientProperties clientProperties;

    // Default constructor
    protected JxMenu( final ClientProperties pClientProperties,
                      final String bundleName,
                      final String menuName,
                      final String iconFilename ) {
        // Always call the superclass constructor first!
        super();

        clientProperties = pClientProperties;

        try {
            initMenu( bundleName, menuName, iconFilename );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private final void initMenu( final String bundleName,
                                 final String menuName,
                                 final String iconFilename ) {
        final ResourceBundle resourceBundle = GlobalUtilities.getResourceBundle(
                bundleName,
                clientProperties.locale,
                false );

        // Set all the resources for the menu item (e.g. text, mnemonic, icon).
        ButtonUtilities.setButtonResources( this,
                                            menuName,
                                            null,
                                            iconFilename,
                                            resourceBundle,
                                            clientProperties.systemType
                                            != SystemType.MACOS );
    }

    // Fully qualified constructor
    public JxMenu( final ClientProperties pClientProperties,
                   final String bundleName,
                   final String menuName,
                   final String enabledIconFilename,
                   final String disabledIconFilename ) {
        // Always call the superclass constructor first!
        super();

        clientProperties = pClientProperties;

        try {
            initMenu( bundleName,
                      menuName,
                      enabledIconFilename,
                      disabledIconFilename );
        }
        catch ( final Exception ex ) {
            ex.printStackTrace();
        }
    }

    private void initMenu( final String bundleName,
                           final String menuName,
                           final String enabledIconFilename,
                           final String disabledIconFilename ) {
        final ResourceBundle resourceBundle = GlobalUtilities.getResourceBundle(
                bundleName,
                clientProperties.locale,
                false );

        // Set all the resources for the menu item (e.g. text, mnemonic, icon).
        ButtonUtilities.setButtonResources( this,
                                            menuName,
                                            null,
                                            enabledIconFilename,
                                            disabledIconFilename,
                                            resourceBundle,
                                            clientProperties.systemType
                                            != SystemType.MACOS );
    }
}
