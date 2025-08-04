/*******************************************************************************
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 ******************************************************************************/
package org.apache.sling.scripting.sightly.apps.aem__002d__training.components.static_.samplestatic;

import java.io.PrintWriter;
import java.util.Collection;
import javax.script.Bindings;

import org.apache.sling.scripting.sightly.render.RenderUnit;
import org.apache.sling.scripting.sightly.render.RenderContext;

public final class samplestatic_html extends RenderUnit {

    @Override
    protected final void render(PrintWriter out,
                                Bindings bindings,
                                Bindings arguments,
                                RenderContext renderContext) {
// Main Template Body -----------------------------------------------------------------------------

Object _global_model = null;
Object _dynamic_item = bindings.get("item");
Collection var_collectionvar5_list_coerced$ = null;
Collection var_collectionvar17_list_coerced$ = null;
out.write("Hello from Sample Component\n\n");
_global_model = renderContext.call("use", com.aem.training.core.models.SampleComponentModel.class.getName(), obj());
out.write("\n\n    ");
{
    Object var_testvariable0 = renderContext.getObjectModel().resolveProperty(_global_model, "customText");
    if (renderContext.getObjectModel().toBoolean(var_testvariable0)) {
        out.write("<h1>");
        {
            Object var_1 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_global_model, "customText"), "text");
            out.write(renderContext.getObjectModel().toString(var_1));
        }
        out.write("</h1>");
    }
}
{
    String var_2 = (("\n\nmodified by : " + renderContext.getObjectModel().toString(renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_global_model, "ModifiedBy"), "text"))) + "\n\n");
    out.write(renderContext.getObjectModel().toString(var_2));
}
{
    String var_3 = (("<!--    <ul data-sly-list=\"" + renderContext.getObjectModel().toString(renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_global_model, "staticList"), "comment"))) + "\">-->");
    out.write(renderContext.getObjectModel().toString(var_3));
}
out.write("\n");
{
    String var_4 = (("<!--        <li>" + renderContext.getObjectModel().toString(renderContext.call("xss", _dynamic_item, "comment"))) + "</li>-->");
    out.write(renderContext.getObjectModel().toString(var_4));
}
out.write("\n<!--    </ul>-->\n\n    ");
{
    Object var_collectionvar5 = renderContext.getObjectModel().resolveProperty(_global_model, "students");
    {
        long var_size6 = ((var_collectionvar5_list_coerced$ == null ? (var_collectionvar5_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar5)) : var_collectionvar5_list_coerced$).size());
        {
            boolean var_notempty7 = (var_size6 > 0);
            if (var_notempty7) {
                {
                    long var_end10 = var_size6;
                    {
                        boolean var_validstartstepend11 = (((0 < var_size6) && true) && (var_end10 > 0));
                        if (var_validstartstepend11) {
                            if (var_collectionvar5_list_coerced$ == null) {
                                var_collectionvar5_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar5);
                            }
                            long var_index12 = 0;
                            for (Object item : var_collectionvar5_list_coerced$) {
                                {
                                    boolean var_traversal14 = (((var_index12 >= 0) && (var_index12 <= var_end10)) && true);
                                    if (var_traversal14) {
                                        out.write("<div>\n        <H2>");
                                        {
                                            Object var_15 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(item, "name"), "text");
                                            out.write(renderContext.getObjectModel().toString(var_15));
                                        }
                                        out.write("</H2>\n        <H3>");
                                        {
                                            Object var_16 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(item, "course"), "text");
                                            out.write(renderContext.getObjectModel().toString(var_16));
                                        }
                                        out.write("</H3>\n    </div>\n");
                                    }
                                }
                                var_index12++;
                            }
                        }
                    }
                }
            }
        }
    }
    var_collectionvar5_list_coerced$ = null;
}
out.write("\n\n    ");
{
    Object var_collectionvar17 = renderContext.getObjectModel().resolveProperty(_global_model, "staticList");
    {
        long var_size18 = ((var_collectionvar17_list_coerced$ == null ? (var_collectionvar17_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar17)) : var_collectionvar17_list_coerced$).size());
        {
            boolean var_notempty19 = (var_size18 > 0);
            if (var_notempty19) {
                {
                    long var_end22 = var_size18;
                    {
                        boolean var_validstartstepend23 = (((0 < var_size18) && true) && (var_end22 > 0));
                        if (var_validstartstepend23) {
                            if (var_collectionvar17_list_coerced$ == null) {
                                var_collectionvar17_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar17);
                            }
                            long var_index24 = 0;
                            for (Object item : var_collectionvar17_list_coerced$) {
                                {
                                    boolean var_traversal26 = (((var_index24 >= 0) && (var_index24 <= var_end22)) && true);
                                    if (var_traversal26) {
                                        out.write("<p>");
                                        {
                                            Object var_27 = renderContext.call("xss", item, "text");
                                            out.write(renderContext.getObjectModel().toString(var_27));
                                        }
                                        out.write("</p>\n");
                                    }
                                }
                                var_index24++;
                            }
                        }
                    }
                }
            }
        }
    }
    var_collectionvar17_list_coerced$ = null;
}
out.write("\n\n");


// End Of Main Template Body ----------------------------------------------------------------------
    }



    {
//Sub-Templates Initialization --------------------------------------------------------------------



//End of Sub-Templates Initialization -------------------------------------------------------------
    }

}

